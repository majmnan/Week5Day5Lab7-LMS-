package com.example.learningmanagementsystem.Controller;

import Api.ApiResponse;
import com.example.learningmanagementsystem.Model.Administrator;
import com.example.learningmanagementsystem.Service.AdministratorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/administrators")
@RequiredArgsConstructor
public class AdministratorController {

    private final AdministratorService administratorService;

    @GetMapping("/get")
    public ResponseEntity<?> getAdministrators(){
        return ResponseEntity.status(HttpStatus.OK).body(administratorService.getAdministrators());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addAdministrator(@RequestBody @Valid Administrator administrator, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        administratorService.addAdministrator(administrator);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Administrator added successfully."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAdministrator(@PathVariable String id, @RequestBody@Valid Administrator administrator, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        boolean updated = administratorService.updateAdministrator(id, administrator);
        if(updated){
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Administrator updated successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Administrator not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAdministrator(@PathVariable String id){
        boolean deleted = administratorService.deleteAdministrator(id);
        if(deleted){
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Administrator deleted successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Administrator not found"));
    }

    @GetMapping("/get-role/{role}")
    public ResponseEntity<?> getAdministratorByRole(@PathVariable String role){
        if( !role.matches("^(principal|grade coordinator|advisor)$"))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("administrator role should be principal or grade coordinator or advisor"));
        ArrayList<Administrator> roleAdministrator = administratorService.getAdministratorsByRole(role);
        if(roleAdministrator.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("There is no administrator in this role"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(roleAdministrator);
    }

    @GetMapping("/get-grade/{grade}")
    public ResponseEntity<?> getAdministratorsByManagedGrade(@PathVariable String grade){
        if(!grade.matches("^(general|grade 1|grade 2|grade 3)$"))
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("grade should be general, grade 1, grade 2 or grade 3"));
        ArrayList<Administrator> gradeAdministrator = administratorService.getAdministratorsByManagedGrade(grade);
        if(gradeAdministrator.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("There is no administrator admins this grade"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(gradeAdministrator);
    }

    @PutMapping("/increase-salary/{id}")
    public ResponseEntity<?> increaseSalaryById(@PathVariable String id){
        boolean increased = administratorService.increaseSalary(id);
        if(increased){
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("salary increased successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Administrator not found"));
    }

    @PutMapping("/promote/{id}")
    public ResponseEntity<?> promote(@PathVariable String id){
        int status = administratorService.promote(id);
        if(status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Administrator not found"));
        if(status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Administrator is the principal!!"));
        if(status == -3)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("doesn't applied rules to be promoted"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("promoted successfully"));
    }

}
