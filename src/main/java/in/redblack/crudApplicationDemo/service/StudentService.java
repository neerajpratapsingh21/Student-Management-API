package in.redblack.crudApplicationDemo.service;

import in.redblack.crudApplicationDemo.dto.CreateStudentRequestDto;
import in.redblack.crudApplicationDemo.dto.CreateStudentResponseDto;
import in.redblack.crudApplicationDemo.dto.UpdateStudentRequestDto;
import in.redblack.crudApplicationDemo.dto.UpdateStudentResponseDto;
import in.redblack.crudApplicationDemo.entity.Student;
import in.redblack.crudApplicationDemo.exception.DuplicateResourceException;
import in.redblack.crudApplicationDemo.exception.ResourceNotFoundException;
import in.redblack.crudApplicationDemo.repositiry.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepositiry;

    public StudentService(StudentRepository studentRepositiry) {
        this.studentRepositiry = studentRepositiry;
    }

    public CreateStudentResponseDto createStudent(
            CreateStudentRequestDto studentReqDto){
        Student student = mapToEntity(studentReqDto);

        if(emailExists(student)) {
            throw new DuplicateResourceException("Student with email " + student.getEmail()
                    + " already exists");
        }

        Student studentResp = studentRepositiry.save(student);

        return mapToDto(studentResp);
    }

    public CreateStudentResponseDto getById(Long id) {
        Student studentResp =
                studentRepositiry.findByIdAndDeletedIsFalse(id)
                        .orElseThrow(() ->
                                new  ResourceNotFoundException("Student with Id "+id+" is not found"));

            return mapToDto(studentResp);
        }
    public CreateStudentResponseDto getByRollNo(int rollNo) {
        Student studentResp = studentRepositiry
                        .findByRollNoAndDeletedIsFalse(rollNo)
                        .orElseThrow(() ->
                        new ResourceNotFoundException("Student with rollNo "+rollNo+" is not found"));
        return mapToDto(studentResp);
    }

    public List<CreateStudentResponseDto> getByName(String name) {
        List<Student> studentList= studentRepositiry.findByNameAndDeletedIsFalse(name);
        return studentList.stream()
                .map(this::mapToDto)
                .toList();

    }
    public List<CreateStudentResponseDto> getAll() {
        List<Student> studentList =
                studentRepositiry.findByDeletedIsFalse();
        return studentList.stream()
                .map(this::mapToDto)
                .toList();
    }

    public UpdateStudentResponseDto updateStudent(Long id,
                                 UpdateStudentRequestDto studentreq) {
        Student existingStudent =
                studentRepositiry.findByIdAndDeletedIsFalse(id)
                        .orElseThrow(() ->
                                new  ResourceNotFoundException("Student with Id "+id+" is not found"));

        existingStudent.setName(studentreq.getName());
        existingStudent.setRollNo(studentreq.getRollNo());
        existingStudent.setAge(studentreq.getAge());
        existingStudent.setSubject(studentreq.getSubject());
        existingStudent.setUpdatedAt(LocalDateTime.now());
        Student savedStudent = studentRepositiry.save(existingStudent);
        return mapToUpdateDto(savedStudent);
    }
    public UpdateStudentResponseDto updateStudentPartially(Long id,
                                                          UpdateStudentRequestDto studentreq) {
        Student existingStudent =
                studentRepositiry.findByIdAndDeletedIsFalse(id)
                        .orElseThrow(() ->
                                new  ResourceNotFoundException("Student with Id "+id+" is not found"));

        if(studentreq.getName() != null) existingStudent.setName(studentreq.getName());
        if(studentreq.getRollNo() != 0) existingStudent.setRollNo(studentreq.getRollNo());
        if(studentreq.getAge() != 0) existingStudent.setAge(studentreq.getAge());
        if(studentreq.getSubject() != null) existingStudent.setSubject(studentreq.getSubject());
        Student savedStudent = studentRepositiry.save(existingStudent);
        return mapToUpdateDto(savedStudent);
    }

    public void deleteStudent(Long id) {
        Student studentToBeDeleted = studentRepositiry
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student with Id " + id + " is not found"));
        studentRepositiry.delete(studentToBeDeleted);
    }
    public void deleteStudentSoftly(Long id) {
        Student studentToBeDeleted = studentRepositiry
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student with id " + id + " not found"));

        studentToBeDeleted.setDeleted(true);
        studentRepositiry.save(studentToBeDeleted);
    }


    public void restoreStudent(Long id) {
        Student studentToRestore =
                studentRepositiry
                        .findByIdAndDeletedIsTrue(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Student with id " + id + " not found"));
        studentToRestore.setDeleted(false);
        studentRepositiry.save(studentToRestore);
    }



    private Student mapToEntity(CreateStudentRequestDto studentReqDto) {
        Student student = new Student();

        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setEmail(studentReqDto.getEmail());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        student.setDeleted(false);

        return student;

    }
    private CreateStudentResponseDto mapToDto(Student student) {
        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student saved successfully");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;

    }
    private UpdateStudentResponseDto mapToUpdateDto(Student student) {
        UpdateStudentResponseDto responseDto = new UpdateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student updated successfully");
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }
    private boolean emailExists(Student student) {
        return studentRepositiry.existsByEmail(student.getEmail());
    }
}
