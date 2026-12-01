package in.redblack.crudApplicationDemo.controller;
import in.redblack.crudApplicationDemo.dto.CreateStudentRequestDto;
import in.redblack.crudApplicationDemo.dto.CreateStudentResponseDto;
import in.redblack.crudApplicationDemo.dto.UpdateStudentRequestDto;
import in.redblack.crudApplicationDemo.dto.UpdateStudentResponseDto;
import in.redblack.crudApplicationDemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
   private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
  public ResponseEntity<CreateStudentResponseDto> create(
          @Valid @RequestBody CreateStudentRequestDto studentReqDto){
            CreateStudentResponseDto createdStudent =
                    studentService.createStudent(studentReqDto);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(createdStudent);
  }
  @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDto> getById(@PathVariable Long id){
      CreateStudentResponseDto studentResp =
              studentService.getById(id);

      return ResponseEntity.ok(studentResp);
    }
    @GetMapping("rollNo/{rollNo}")
    public ResponseEntity<CreateStudentResponseDto> getByRollNo(@PathVariable int rollNo){
        CreateStudentResponseDto studentresp =
                studentService.getByRollNo(rollNo);

        return ResponseEntity.ok(studentresp);
    }
    @GetMapping("/name/{name}")
    public ResponseEntity<List<CreateStudentResponseDto>> getByName(@PathVariable String name){
        List<CreateStudentResponseDto> studentresp =
                studentService.getByName(name);

        return ResponseEntity.ok(studentresp);
    }
    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDto>> getAll(){
        List<CreateStudentResponseDto> studentList =
                studentService.getAll();

        return ResponseEntity.ok(studentList);
    }
    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDto> update(@PathVariable Long id,
                                                         @Valid  @RequestBody UpdateStudentRequestDto studentReq){
        UpdateStudentResponseDto studentResp =
                studentService.updateStudent(id,studentReq);

    return  ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id){
        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updatePartial(@PathVariable Long id,
                                                                  @Valid     @RequestBody UpdateStudentRequestDto studentreq){
        UpdateStudentResponseDto studentresp =
                studentService.updateStudentPartially(id,studentreq);
        return  ResponseEntity.ok(studentresp);
    }
    @PatchMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id) {
       studentService.deleteStudentSoftly(id);

        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/restore/{id}")
    public ResponseEntity<String> restoreStudentById(@PathVariable Long id) {
        studentService.restoreStudent(id);

        return ResponseEntity.ok(" Record restored");
    }


}
