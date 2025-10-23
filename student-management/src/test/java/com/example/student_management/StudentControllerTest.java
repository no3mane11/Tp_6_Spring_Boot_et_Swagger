package com.example.student_management;

// IMPORTS CORRIGÉS
import com.example.student_management.controllers.StudentController;
import com.example.student_management.entity.Student;
import com.example.student_management.services.StudentService;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    @Test
    void testSaveStudent() {
        Student student = new Student();
        student.setId(1);
        student.setNom("Mido");

        // Mocking the service layer save method
        when(studentService.save(any(Student.class))).thenReturn(student);

        // Call the controller method
        ResponseEntity<Student> response = studentController.save(student);

        // Assertions
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Mido", response.getBody().getNom());
    }

    @Test
    void testDeleteStudentSuccess() {
        // Mock the service layer delete method for success
        when(studentService.delete(1)).thenReturn(true);
        ResponseEntity<Void> response = studentController.delete(1);

        // Assertions
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    // Ajout d'un test pour vérifier le cas 404/NOT_FOUND
    @Test
    void testDeleteStudentNotFound() {
        // Mock the service layer delete method for failure (ID not found)
        when(studentService.delete(99)).thenReturn(false);
        ResponseEntity<Void> response = studentController.delete(99);

        // Assertions
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }


    @Test
    void testFindAllStudents() {
        Student student1 = new Student();
        Student student2 = new Student();
        // Mock the service layer findAll method
        when(studentService.findAll()).thenReturn(Arrays.asList(student1, student2));

        ResponseEntity<List<Student>> response = studentController.findAll();

        // Assertions
        assertEquals(2, response.getBody().size());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testCountStudents() {
        // Mock the service layer countStudents method
        when(studentService.countStudents()).thenReturn(10L);
        ResponseEntity<Long> response = studentController.countStudent();

        // Assertions
        assertEquals(10L, response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testFindByYear() {
        // 1. Définition du résultat simulé (Collection<Object[]>)
        Collection<Object[]> mockResult = Arrays.asList(new Object[]{2000, 5L}, new Object[]{2001, 3L});

        // 2. CORRECTION : Simuler le retour du type spécifique connu (Object[])
        // La méthode 'thenReturn' fonctionne mieux si on simule le type le plus précis.
        when(studentService.findNbrStudentByYear()).thenReturn(mockResult); // <--- REVENIR au type de mockResult (Collection<Object[]>)

        ResponseEntity<Collection<?>> response = studentController.findByYear();

        // Assertions
        assertEquals(2, response.getBody().size());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }
}