package com.snehal.springboot001.repository;

import com.snehal.springboot001.model.Student;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@AllArgsConstructor
public class StudentRepository {

    private JdbcTemplate jdbcTemplate;

    public int addStudent(Student student) {
        return jdbcTemplate.update(
                "insert into students(name,email,phone) values(?,?,?)",
                student.name(),
                student.email(),
                student.phone()
        );
    }
    public int updateStudent(Student student) {
        return jdbcTemplate.update(
                "update students set name = ?,email=?,phone = ? where id = ?",
                student.name(),
                student.email(),
                student.phone(),
                student.id()
        );
    }
    public int deleteStudent(int id) {
        return jdbcTemplate.update(
                "delete from students where id = ?", id
        );
    }
    public Student findById(int id) {
        return jdbcTemplate.queryForObject(
                "select * from students where id = ?",
                (rs, n) -> new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                ), id
        );
    }
    public List<Student> findAll() {
        return jdbcTemplate.query(
                "select * from students",
                (rs, n) -> new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                )
        );
    }

}
