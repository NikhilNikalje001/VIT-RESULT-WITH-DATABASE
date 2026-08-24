



package com.vitresult.service;

import com.vitresult.entity.Student;
import com.vitresult.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student saveStudent(Student s){

        double javaFinal =
                (s.getJavaMse()*0.30) +
                (s.getJavaEse()*0.70);

        double dbmsFinal =
                (s.getDbmsMse()*0.30) +
                (s.getDbmsEse()*0.70);

        double osFinal =
                (s.getOsMse()*0.30) +
                (s.getOsEse()*0.70);

        double cnFinal =
                (s.getCnMse()*0.30) +
                (s.getCnEse()*0.70);

        double total =
                javaFinal +
                dbmsFinal +
                osFinal +
                cnFinal;

        double percentage = total / 4;

        String grade;

        if(percentage>=90)
            grade="S";
        else if(percentage>=80)
            grade="A";
        else if(percentage>=70)
            grade="B";
        else if(percentage>=60)
            grade="C";
        else if(percentage>=50)
            grade="D";
        else
            grade="F";

        s.setTotal(total);
        s.setPercentage(percentage);
        s.setGrade(grade);

        return repository.save(s);
    }
}