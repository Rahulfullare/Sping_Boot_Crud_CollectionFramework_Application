package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;

import java.util.* ;
@RestController
public class EmployeeController {

    ArrayList<Employee> al = new ArrayList<Employee>() ;

    @PostMapping("/save")
    public String save(@RequestBody Employee employee){

        boolean b  = al.add(employee);
        if(b){
                return "Employee has been saved successfully";
        }
        else{
            return "Employee could not be saved";
        }
    }
    @GetMapping("/fetchAll")
    public ArrayList<Employee> getAll(){
            return  al ;
    }
    @GetMapping("/getByName/{n}")
    public Employee getEmployeeByName(@PathVariable("n") String n){
        Employee emp = null ;
        for(Employee e:al){
            if(e.getName().equals(n)){
                emp = e ;
            }
        }
        return emp ;

    }

    @DeleteMapping("/deleteName/{n}")
    public String deleteEmployeeByName(@PathVariable("n") String n) {
        Employee toDelete = null;

        for (Employee e : al) {
            if (e.getName().equals(n)) {
                toDelete = e;
                break;
            }
        }

        if (toDelete != null) {
            al.remove(toDelete);
            return "Employee has been deleted successfully";
        } else {
            return "Employee could not be deleted";
        }
    }

    @PutMapping("/update/{n}")
    public String updateEmployee(@PathVariable("n") String n ,@RequestBody Employee employee){
            for(Employee e:al){
                if(e.getName().equals(n)){
                    e.setName(employee.getName());
                    e.setEmail(employee.getEmail());
                    e.setPhone(employee.getPhone());

                    return "Employee has been updated successfully";

                }
            }
            return "Employee could not be updated";

    }





}
