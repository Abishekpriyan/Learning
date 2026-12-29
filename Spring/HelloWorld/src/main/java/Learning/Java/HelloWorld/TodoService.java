package Learning.Java.HelloWorld;

import Learning.Java.HelloWorld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

//    public void printTodos(){
//        System.out.println(todoRepository.getAllTodos());
//    }

    public Todo createTodo(Todo todo){
        return todoRepository.save(todo);
    }

    public Todo getTodoById(Long id){
        return todoRepository.getReferenceById(id);
    }
}
