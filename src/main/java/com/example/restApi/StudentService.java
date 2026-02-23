package com.example.restApi;

import org.springframework.stereotype.Service;
import java.sql.*;
import java.util.*;

@Service
public class StudentService {

    private final String url = "jdbc:mysql://localhost:3306/first";
    private final String user = "root";
    private final String pass = "Aarti@2201";

    public List<Student> getAll() throws Exception {
        List<Student> list = new ArrayList<>();
        Connection con = DriverManager.getConnection(url, user, pass);
        PreparedStatement ps = con.prepareStatement("select * from stud");
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Student(rs.getInt("id"), rs.getString("name")));
        }

        con.close();
        return list;
    }

    public Student getById(int id) throws Exception {
        Connection con = DriverManager.getConnection(url, user, pass);
        PreparedStatement ps = con.prepareStatement("select * from stud where id=?");
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return new Student(rs.getInt("id"), rs.getString("name"));
        }

        con.close();
        return null;
    }

    public void create(Student s) throws Exception {
        Connection con = DriverManager.getConnection(url, user, pass);
        PreparedStatement ps = con.prepareStatement("insert into stud(name) values(?)");
        ps.setString(1, s.getName());
        ps.executeUpdate();
        con.close();
    }

    public void update(int id, Student s) throws Exception {
        Connection con = DriverManager.getConnection(url, user, pass);
        PreparedStatement ps = con.prepareStatement("update stud set name=? where id=?");
        ps.setString(1, s.getName());
        ps.setInt(2, id);
        ps.executeUpdate();
        con.close();
    }

    public void delete(int id) throws Exception {
        Connection con = DriverManager.getConnection(url, user, pass);
        PreparedStatement ps = con.prepareStatement("delete from stud where id=?");
        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}