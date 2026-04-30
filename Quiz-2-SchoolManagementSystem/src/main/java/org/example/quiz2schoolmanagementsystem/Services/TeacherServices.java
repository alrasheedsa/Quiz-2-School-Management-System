package org.example.quiz2schoolmanagementsystem.Services;

import org.example.quiz2schoolmanagementsystem.Model.TeacherModel;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.util.ArrayList;

@Service
public class TeacherServices {

    ArrayList<TeacherModel> teachersArray = new ArrayList<>();

    public void addTeacher(TeacherModel teacherModel){
        teachersArray.add(teacherModel);
    }

    public ArrayList<TeacherModel> getAllTeachers(){
        return teachersArray;
    }

    public boolean updateTeacher(String id, TeacherModel teacherModel){

        for (int i=0; i <teachersArray.size(); i++){
            if(teachersArray.get(i).getId().equals(id)){
                teachersArray.set(i, teacherModel);
                return true;
            }
        }return false;
    }

    public boolean deleteTeacher(String id){
        for(int i=0; i<teachersArray.size(); i++){
            if(teachersArray.get(i).getId().equals(id)){
                teachersArray.remove(i);
                return true;
            }
        }return false;
    }

    public TeacherModel getTeacher(String id){
        for (int i=0; i<teachersArray.size(); i++){
            if(teachersArray.get(i).getId().equals(id)){
                return teachersArray.get(i);
            }
        }return null;
    }

    public ArrayList<TeacherModel> getTeachersSalary(double salary){

        ArrayList<TeacherModel> teachersSalaryArray = new ArrayList<>();

        for (int i=0; i<teachersArray.size(); i++){
            if(teachersArray.get(i).getSalary()>=salary){
                teachersSalaryArray.add(teachersArray.get(i));
            }
        } return teachersSalaryArray;
    }

}
