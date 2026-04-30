package org.example.quiz2schoolmanagementsystem.Services;
import org.example.quiz2schoolmanagementsystem.Model.StudentModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentServices {

    ArrayList<StudentModel> studentArray = new ArrayList<>();// create array to store Students

    public void addStudent(StudentModel studentModel){
        studentArray.add(studentModel);//Method for adding student
    }

    public ArrayList<StudentModel> getAllStudent(){
        return studentArray;//Method for Get all students
    }

    public boolean updateStudent(String id, StudentModel studentModel){ //Method for update student

        for(int i=0; i<studentArray.size();i++){
            if(studentArray.get(i).getId().equals(id)){
                studentArray.set(i,studentModel);
                return true;
            }
        } return false;
    }

    public boolean deleteStudent(String id) { //Method for delete student
        for (int i = 0; i < studentArray.size(); i++) {
            if (studentArray.get(i).getId().equals(id)) {
                studentArray.remove(i);
                return true;
            }
        }
        return false;
    }

    public StudentModel getStudentByName(String name){//Method for get one student
        for (int i=0; i<studentArray.size(); i++){
            if(studentArray.get(i).getName().equalsIgnoreCase(name)){
                return studentArray.get(i);
            }
        }return null;
    }

    public ArrayList<StudentModel> getStudentsByMajor(String major){

        ArrayList<StudentModel> studentMajor =new ArrayList<>();

        for(int i=0; i<studentArray.size(); i++){
            if(studentArray.get(i).getMajor().equalsIgnoreCase(major)){
                studentMajor.add(studentArray.get(i));
            }
        } return studentMajor;
    }
}
