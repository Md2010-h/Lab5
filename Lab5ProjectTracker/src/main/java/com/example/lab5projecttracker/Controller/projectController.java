package com.example.lab5projecttracker.Controller;


import com.example.lab5projecttracker.API.ApiResponse;
import com.example.lab5projecttracker.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class projectController {


    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Project> getProject() {

        return projects;
    }

    @PostMapping("/add")
    public ApiResponse addProject(@RequestBody Project project) {

        projects.add(project);

        return new ApiResponse("project added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateProject(@PathVariable int index, @RequestBody Project project) {
        projects.set(index, project);

        return new ApiResponse("project updated successfully");

    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteProject(@PathVariable int index) {
        projects.remove(index);

        return new ApiResponse("Project deleted successfully");
    }


    // extra end point
    @PutMapping("/update/status/{index}/{status}")
    public ApiResponse changeStatus(@PathVariable int index, @PathVariable boolean status) {

        projects.get(index).setStatus(status);
        return new ApiResponse("Status updated successfully");

    }





    @GetMapping("/search-by-title/{title}")
    public Project searchProject(@PathVariable String title){

        for(int i=0;i<projects.size();i++){
            if (projects.get(i).getTitle().equalsIgnoreCase(title)){
                return projects.get(i);
            }
        }
        return null;
    }




    @GetMapping("/get-by-company-name/{companyName}")
    public ArrayList<Project> getByCompanyName(@PathVariable String companyName){
        ArrayList<Project> companyProjects = new ArrayList<>();

        for (int i=0; i<projects.size();i++){
            if (projects.get(i).getCompanyName().equalsIgnoreCase(companyName)){
                companyProjects.add(projects.get(i));
            }
        }

        return companyProjects;
    }








}
