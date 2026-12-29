package Learning.Java.HelloWorld;

import Learning.Java.HelloWorld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/todo")

public class TodoController {

    @Autowired
    private TodoService todoService;
    @GetMapping("/get")
    String getTodo(){
//        todoService.printTodos();
        return "Todo Controller";
    }

//    @GetMapping("/{id}")
//    String getTodoId(@PathVariable long id){
//        return "Todo With ID : " + id;
//    }

    @GetMapping("")
    String getTodoIdParam(@RequestParam long id){
        return "Todo With ID : " + id;
    }

//    @GetMapping("/create")
//    String getTodoId(@RequestParam String username, @RequestParam long password){
//        return "Todo With Username : " + username + " and Password : " + password;
//    }
//    The below uses the Request Body annotation to get the credentials

//    @PostMapping("/create")
//    String createTodoId(@RequestBody String body){
//        return body;
//    }

    @PostMapping("/create")
    ResponseEntity<Todo> createUser(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoId(@PathVariable Long id){
        return new ResponseEntity<>(todoService.getTodoById(id), HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    String updateTodoId(@PathVariable long id){
        return "Update Todo With ID : " + id;
    }

    @DeleteMapping("/delete/{id}")
    String deleteTodoId(@PathVariable long id){
        return "Delete Todo With ID : " + id;
    }
}
