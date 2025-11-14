package com.example.learningmanagementsystem.Service;

import com.example.learningmanagementsystem.Model.Administrator;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;

@Service
public class AdministratorService {
    ArrayList<Administrator> administrators= new ArrayList<>();

    public ArrayList<Administrator> getAdministrators(){
        return administrators;
    }

    public void addAdministrator(Administrator administrator){
        administrators.add(administrator);
    }

    public boolean updateAdministrator(String id, Administrator administrator){
        for(int i = 0; i<administrators.size(); i++){
            Administrator a = administrators.get(i);
            if(a.getId().equals(id)){
                administrators.set(i, administrator);
                return true;
            }
        }
        return false;
    }

    public boolean deleteAdministrator(String id){
        for(int i = 0; i<administrators.size(); i++){
            Administrator a = administrators.get(i);
            if(a.getId().equals(id)){
                administrators.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Administrator> getAdministratorsByRole(String role){
        ArrayList<Administrator> roleAdministrators = new ArrayList<>();
        for(Administrator a : administrators){
            if(a.getRole().equals(role)){
                roleAdministrators.add(a);
            }
        }
        return roleAdministrators;
    }

    public ArrayList<Administrator> getAdministratorsByManagedGrade(String grade){
        ArrayList<Administrator> gradeAdministrators = new ArrayList<>();
        for(Administrator a : administrators){
            if(a.getManagedGrade().equals(grade) || a.getManagedGrade().equals("general")){
                gradeAdministrators.add(a);
            }
        }
        return gradeAdministrators;
    }

    public boolean increaseSalary(String id){
        for (Administrator a : administrators) {
            if (a.getId().equals(id)) {
                int workYears = Period.between(a.getHireDate(), LocalDate.now()).getYears();
                if (workYears < 5)
                    a.setSalary(a.getSalary() * 1.02);
                else if (workYears < 15)
                    a.setSalary(a.getSalary() * 1.05);
                else
                    a.setSalary(a.getSalary() * 1.10);
                return true;
            }
        }
        return false;
    }

    public int promote(String id){
        Administrator administrator = null;
        for(Administrator a : administrators){
            if(a.getId().equals(id)){
                administrator = a;
                break;
            }
        }
        if(administrator == null){
            return -1; //administrator not found
        }
        if(administrator.getRole().equals("principal")) {
            return -2; //can't promote the principal!
        }
        return promoteToPrincipal(administrator) ? 1 : -3;
    }

    public boolean promoteToPrincipal(Administrator a){
        int workYears = Period.between(a.getHireDate(), LocalDate.now()).getYears();
        if(workYears < 10 || a.getAge() < 40){
            return false; //doesn't applied
        }
        a.setRole("principal");
        return true;
    }

}
