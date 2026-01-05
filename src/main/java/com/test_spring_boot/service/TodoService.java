package com.test_spring_boot.service;

import com.test_spring_boot.model.Todo;
import com.test_spring_boot.respository.TodoRespository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    @Autowired
    TodoRespository todoRespository;
    @Transactional
    public void testingSave_SaveAndFlush(){
        Todo todo1 = new Todo();
        todo1.setTitle("Test save");
        todo1.setCompleted(false);

        //save
        todoRespository.save(todo1);
        System.out.println(todoRespository.findFirstByTitle("Test save").isPresent());
        //saveAndFlush
        Todo todo2 = new Todo();
        todo1.setTitle("Test SaveAndFlush");
        todo1.setCompleted(false);

        todoRespository.saveAndFlush(todo2);
    }
}
