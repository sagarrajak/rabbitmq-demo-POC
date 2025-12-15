package com.debaterr.app.reabbitmq.demo.control

import com.debaterr.app.reabbitmq.demo.config.directexchange.DirectExchangeProducer
import com.debaterr.app.reabbitmq.demo.config.fanout.RabbitProducer
import com.debaterr.app.reabbitmq.demo.dto.CourseDto
import com.debaterr.app.reabbitmq.demo.dto.CreateTodoDto
import com.debaterr.app.reabbitmq.demo.dto.TodoRequest
import com.debaterr.app.reabbitmq.demo.proto.Course
import com.debaterr.app.reabbitmq.demo.proto.CreateTodoResponse
import com.debaterr.app.reabbitmq.demo.proto.GenericEvent
import com.debaterr.app.reabbitmq.demo.proto.Student
import com.debaterr.app.reabbitmq.demo.proto.Todo
import com.debaterr.app.reabbitmq.demo.publisher.RabbitMqProducer
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.util.UUID
import kotlin.String

@RestController
@RequestMapping("/api/v1")
class MessageController(
    private val producer: RabbitMqProducer,
    private val pubSubProducer: RabbitProducer,
    private val directExchangeProducer: DirectExchangeProducer
) {
    @GetMapping("/publish")
    public fun sendMessage(@RequestParam("message") message: String): ResponseEntity<String> {
        return try {
            producer.sendMessage(message)
            ResponseEntity.ok("Send")
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body("something went wrong!");
        }
    }

    @PostMapping("course")
    fun createCourse(@RequestBody course: CourseDto): ResponseEntity<CourseDto> {
        // You can process, save to DB, publish to RabbitMQ etc.
        println("Received course: $course")

        val build = Course.newBuilder()
            .setCourseName(course.courseName)
            .setId(course.id)
            .addAllStudent(course.student.map { s ->
                Student.newBuilder()
                    .setId(s.id)
                    .setEmail(s.email)
                    .setFirstName(s.firstName)
                    .setLastName(s.lastName)
                    .build();
            })
            .build()

        producer.sendCourse(GenericEvent.newBuilder().setCourse(build).build());
        // returning same payload for now
        return ResponseEntity.ok(course)
    }


    @PostMapping("todo")
    fun createTodo(
        @RequestBody request: CreateTodoDto
    ): ResponseEntity<TodoRequest> {

        val todo = Todo.newBuilder()
            .setId(UUID.randomUUID().toString())
            .setTitle(request.title)
            .setDescription(request.description)
            .setCompleted(false)
            .build()

        val event = GenericEvent.newBuilder().setTodo(todo).build()
//        pubSubProducer.sendMessage(event);
        val todoRequest = TodoRequest(
            todo.id,
            todo.title,
            todo.description,
            todo.completed
        )
        if (arrayOf("info", "warning", "error").any({ it == request.severity })) {
            directExchangeProducer.convertAndSend(event, request.severity)
        }

        return ResponseEntity.ok(todoRequest);
    }





}