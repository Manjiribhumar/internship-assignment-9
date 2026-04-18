package org.example;

import com.github.javafaker.Faker;

import org.example.role.Role;
import org.example.role.User;
import org.example.role.UserRoleMapping;

import java.io.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Faker faker = new Faker();
        File obj = new File("C:\\Users\\Perennial\\untitled\\src\\main\\java\\org\\example\\UserRole.sql");
        File obj1 = new File("C:\\Users\\Perennial\\untitled\\src\\main\\java\\org\\example\\User.sql");
//         if(!obj.exists()){
//             obj.createNewFile();
//         }
        if (!obj.exists()) {
            obj.createNewFile();
        }
        if (!obj1.exists()) {
            obj1.createNewFile();
        }
        FileWriter fw = new FileWriter(obj);
        FileWriter fw1 = new FileWriter(obj1);
        fw.write("CREATE TABLE usersMapping (id INT PRIMARY KEY, name VARCHAR(255), email VARCHAR(255), phoneNumber VARCHAR(255), role VARCHAR(255));\n");
        fw1.write("CREATE TABLE users (id INT PRIMARY KEY, name VARCHAR(255), email VARCHAR(255), phoneNumber VARCHAR(255));\n");


        for (int i = 1; i <= 500; i++) {

            if (i <= 200) {
                User user = new User();
                user.setId(faker.number().numberBetween(1, 200));
                user.setName(faker.name().fullName());
                user.setEmail(faker.internet().emailAddress());
                user.setPhoneNumber(faker.phoneNumber().phoneNumber());
                String statement = String.format("insert into users values(%d,'%s', '%s', '%s');", user.getId(), user.getName(), user.getEmail(), user.getPhoneNumber()+ "\n");
                //String statement = "insert into users values('"+user.getId()+"', '"+user.getName()+"', '"+user.getEmail()+"', '"+user.getPhoneNumber()+"');\n";
                fw1.write(statement);


                //Creating the UserMapper and Mapping them
                UserRoleMapping userRoleMapping = new UserRoleMapping();
                userRoleMapping.setName(user.getName());
                userRoleMapping.setEmail(user.getEmail());
                userRoleMapping.setPhoneNumber(user.getPhoneNumber());
                userRoleMapping.setId(user.getId());
                userRoleMapping.setRole(Role.PATIENT);
                String statement1 = String.format("insert into usersMapping values(%d,'%s', '%s', '%s','%s');", userRoleMapping.getId(), userRoleMapping.getName(), user.getEmail(), userRoleMapping.getPhoneNumber(),userRoleMapping.getRole()+ "\n");
                //String statement1 = "insert into usersMapping values('"+userRoleMapping.getId()+"', '"+userRoleMapping.getName()+"', '"+userRoleMapping.getEmail()+"', '"+userRoleMapping.getPhoneNumber()+"', '"+userRoleMapping.getRole()+"');\n";
                fw.write(statement1);

            } else if (i > 200 && i <= 400) {
                User user = new User();
                user.setId(faker.number().numberBetween(201, 400));
                user.setName(faker.name().fullName());
                user.setEmail(faker.internet().emailAddress());
                user.setPhoneNumber(faker.phoneNumber().phoneNumber());
                String statement = String.format("insert into users values(%d,'%s', '%s', '%s');", user.getId(), user.getName(), user.getEmail(), user.getPhoneNumber()+ "\n");
                //String statement = "insert into users values('"+user.getId()+"', '"+user.getName()+"', '"+user.getEmail()+"', '"+user.getPhoneNumber()+"');\n";
                fw1.write(statement);

                //Creating the UserMapper and Mapping them
                UserRoleMapping userRoleMapping = new UserRoleMapping();
                userRoleMapping.setName(user.getName());
                userRoleMapping.setEmail(user.getEmail());
                userRoleMapping.setPhoneNumber(user.getPhoneNumber());
                userRoleMapping.setId(user.getId());
                userRoleMapping.setRole(Role.STAFF);
                String statement1 = String.format("insert into usersMapping values(%d,'%s', '%s', '%s','%s');", userRoleMapping.getId(), userRoleMapping.getName(), user.getEmail(), userRoleMapping.getPhoneNumber(),userRoleMapping.getRole()+ "\n");
                //String statement1 = "insert into usersMapping values('"+userRoleMapping.getId()+"', '"+userRoleMapping.getName()+"', '"+userRoleMapping.getEmail()+"', '"+userRoleMapping.getPhoneNumber()+"', '"+userRoleMapping.getRole()+"');\n";
                fw.write(statement1);

            } else if (i > 400 && i <= 500) {
                User user = new User();
                user.setId(faker.number().numberBetween(401, 500));
                user.setName(faker.name().fullName());
                user.setEmail(faker.internet().emailAddress());
                user.setPhoneNumber(faker.phoneNumber().phoneNumber());
                String statement = String.format("insert into users values(%d,'%s', '%s', '%s');", user.getId(), user.getName(), user.getEmail(), user.getPhoneNumber()+ "\n");
                //String statement = "insert into users values('"+user.getId()+"', '"+user.getName()+"', '"+user.getEmail()+"', '"+user.getPhoneNumber()+"');\n";
                fw1.write(statement);

                //Creating the UserMapper and Mapping them
                UserRoleMapping userRoleMapping = new UserRoleMapping();
                userRoleMapping.setName(user.getName());
                userRoleMapping.setEmail(user.getEmail());
                userRoleMapping.setPhoneNumber(user.getPhoneNumber());
                userRoleMapping.setId(user.getId());
                String statement1 = String.format("insert into usersMapping values(%d,'%s', '%s', '%s','%s');", userRoleMapping.getId(), userRoleMapping.getName(), user.getEmail(), userRoleMapping.getPhoneNumber(),userRoleMapping.getRole()+ "\n");
                //String statement1 = "insert into usersMapping values('"+userRoleMapping.getId()+"', '"+userRoleMapping.getName()+"', '"+userRoleMapping.getEmail()+"', '"+userRoleMapping.getPhoneNumber()+"', '"+userRoleMapping.getRole()+"');\n";
                fw.write(statement1);


            }
        }
       fw.close();
        fw1.close();


    }

}