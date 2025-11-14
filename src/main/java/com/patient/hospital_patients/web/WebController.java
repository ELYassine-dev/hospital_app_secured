package com.patient.hospital_patients.web;

import com.patient.hospital_patients.entity.Patient;
import com.patient.hospital_patients.repository.PatientRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.io.IOException;

@Controller
@Transactional
@AllArgsConstructor
public class WebController {
    private PatientRepository patientRepository;

@GetMapping("/user/index")
    public String patients(Model model,
                           @RequestParam(name = "page",defaultValue = "0") int page,
                           @RequestParam(name="size", defaultValue = "5") int size,
                           @RequestParam(name="search", defaultValue = "") String search,
                           @RequestParam( defaultValue = "") String key
                           ) {
    Page<Patient> patient=patientRepository.findByNameContaining(search,PageRequest.of(page,size));
        model.addAttribute("patients",patient.getContent());
        model.addAttribute("pages",new int[patient.getTotalPages()]);
    model.addAttribute("currentpage",page);
    model.addAttribute("size",size);
    model.addAttribute("search",search);
    model.addAttribute("pagePatients", patient.getTotalPages());

    return "patients";
    }
@GetMapping("/admin/deletepatient")
    public  String deletepatient(Model model, Long id,
                                 @RequestParam(name = "page",defaultValue = "0") int page,
                                 @RequestParam(name="size", defaultValue = "5") int size,
                                 @RequestParam(name="search", defaultValue = "") String search) {
    Patient patient=patientRepository.findById(id).get();
    patientRepository.delete(patient);

    return "redirect:/user/index?page="+page+"&size="+size+"&search="+search;
    }

@GetMapping("/admin/editpatient")
    public String editpatient(Model model,@RequestParam Long id){
    Patient p=patientRepository.findById(id).orElse(null);
    model.addAttribute("patient",p);
    return"edit";
    }

@PostMapping("/admin/savepatient")
public String savepatient(
        @Valid @ModelAttribute("patient") Patient patient,
        BindingResult bindingResult,
        Model model
//        @RequestParam(defaultValue = "0") int page,
//        @RequestParam(defaultValue = "") String search
) throws IOException {
    if(bindingResult.hasErrors()){
        return "addpatient";
    }
    System.out.println("Saving patient: " + patient);
    patientRepository.save(patient);

    return "redirect:/user/index";
}
//    @PostMapping("/savepatient")
//    public String updatePatient(@ModelAttribute("patient") Patient formPatient) {
//        Patient patient = patientRepository.findById(formPatient.getId())
//                .orElseThrow(() -> new IllegalArgumentException("Invalid patient Id"));
//
//        patient.setName(formPatient.getName());
//        patient.setEmail(formPatient.getEmail());
//        patient.setSick(formPatient.isSick());
//        patient.setBirthdate(formPatient.getBirthdate());
//        patient.setPhone(formPatient.getPhone());
//
//        patientRepository.save(patient);
//        return "redirect:/index";
//    }
@GetMapping("/admin/formulaire")
    public String formulaire(Model model){
        model.addAttribute("patient",new Patient());
        return "addpatient";
    }
    @GetMapping("/")
 public String home(){
     return "redirect:/user/index";
 }
}
