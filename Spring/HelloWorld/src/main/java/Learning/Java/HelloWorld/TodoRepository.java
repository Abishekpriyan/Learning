package Learning.Java.HelloWorld;

import Learning.Java.HelloWorld.models.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

@Component
public interface TodoRepository extends JpaRepository <Todo, Long> {

//    String getAllTodos(){
//        return "All Todos";
//    }

}
