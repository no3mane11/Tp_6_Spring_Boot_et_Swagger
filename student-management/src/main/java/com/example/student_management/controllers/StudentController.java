package com.example.student_management.controllers;

import com.example.student_management.entity.Student;
import com.example.student_management.services.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Student Management", description = "Endpoints pour gérer les étudiants (CRUD et statistiques).")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ===================================
    // POST /students/save
    // ===================================
    @Operation(
            summary = "Ajouter un étudiant",
            description = "Crée un nouvel étudiant et le sauvegarde dans la base de données."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Étudiant créé avec succès",
                    content = @Content(schema = @Schema(implementation = Student.class))),
            @ApiResponse(responseCode = "400", description = "Requête invalide", content = @Content)
    })
    @PostMapping("/save")
    public ResponseEntity<Student> save(@RequestBody Student student) {
        Student savedStudent = studentService.save(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    // ===================================
    // DELETE /students/delete/{id}
    // ===================================
    @Operation(
            summary = "Supprimer un étudiant",
            description = "Supprime un étudiant existant à partir de son identifiant."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Étudiant supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Étudiant non trouvé", content = @Content)
    })
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int id) {
        boolean deleted = studentService.delete(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // ===================================
    // GET /students/all
    // ===================================
    @Operation(
            summary = "Lister tous les étudiants",
            description = "Retourne la liste complète des étudiants enregistrés dans la base."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste récupérée avec succès",
                    content = @Content(schema = @Schema(implementation = Student.class)))
    })
    @GetMapping("/all")
    public ResponseEntity<List<Student>> findAll() {
        List<Student> students = studentService.findAll();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    // ===================================
    // GET /students/count
    // ===================================
    @Operation(
            summary = "Compter les étudiants",
            description = "Renvoie le nombre total d’étudiants enregistrés."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Nombre total d’étudiants récupéré avec succès")
    })
    @GetMapping("/count")
    public ResponseEntity<Long> countStudent() {
        long count = studentService.countStudents();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    // ===================================
    // GET /students/byYear
    // ===================================
    @Operation(
            summary = "Nombre d’étudiants par année",
            description = "Retourne le nombre d’étudiants regroupés par année d’inscription ou promotion."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Données agrégées récupérées avec succès",
                    content = @Content(mediaType = "application/json"))
    })
    @GetMapping("/byYear")
    public ResponseEntity<Collection<?>> findByYear() {
        Collection<?> studentsByYear = studentService.findNbrStudentByYear();
        return new ResponseEntity<>(studentsByYear, HttpStatus.OK);
    }
}
