package com.example.lab5student.Controller;


import com.example.lab5student.API.ApiResponse;
import com.example.lab5student.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class studentController {

            ArrayList<Student> students = new ArrayList<>();

            @GetMapping("/get")
            public ArrayList<Student> getStudent(){

                return students;

            }

            @PostMapping("/add")
            public ApiResponse addStudent(@RequestBody Student student){

                students.add(student);

                return new ApiResponse("student added successfully");
            }

            @PutMapping("/update/{index}")
            public ApiResponse updateStudent(@PathVariable int index, @RequestBody Student student){


                students.set(index,student);

                return new ApiResponse("student updated successfully");


            }

            @DeleteMapping("/delete/{index}")
            public ApiResponse deleteStudent(@PathVariable int index){

                students.remove(index);

                return new ApiResponse("student deleted successfully");

            }


            // extra end point


            @GetMapping("/get-with-category")
            public ArrayList<ArrayList<Student>> getCategory(){

                ArrayList<Student> firstClassHonors = new ArrayList<>();
                ArrayList<Student> secondClassHonors = new ArrayList<>();
                ArrayList<Student> otherStudent = new ArrayList<>();

                for(int i=0;i<students.size();i++){
                    if(students.get(i).getGPA() >= 4.75){
                       firstClassHonors.add(students.get(i));
                    }else if(students.get(i).getGPA() >= 4.25 && students.get(i).getGPA()<4.75){
                        secondClassHonors.add(students.get(i));
                    }else{
                        otherStudent.add(students.get(i));
                    }

                }

                ArrayList<ArrayList<Student>> studentCategories = new ArrayList<>();

                studentCategories.add(firstClassHonors);
                studentCategories.add(secondClassHonors);
                studentCategories.add(otherStudent);

                return studentCategories;

            }



            @GetMapping("/get-greater-than-average-GPA")
            public ArrayList<Student> getWithAvg(){
                int avgCount=0;
                double avgSum=0;
                double averageGPA =0;
                ArrayList<Student> avgGPAStudent = new ArrayList<>();
                for (int i=0; i<students.size();i++){
                    avgSum = avgSum + students.get(i).getGPA();
                    avgCount = avgCount +1;
                }

                if(avgCount!=0) {
                    averageGPA = avgSum / avgCount;
                }

                for (int i=0; i<students.size();i++){
                    if (students.get(i).getGPA() > averageGPA){
                        avgGPAStudent.add(students.get(i));
                    }
                }

                return avgGPAStudent;
            }





















}// end controller
