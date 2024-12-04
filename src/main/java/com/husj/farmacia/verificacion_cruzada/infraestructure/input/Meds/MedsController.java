package com.husj.farmacia.verificacion_cruzada.infraestructure.input.Meds;

import com.husj.farmacia.verificacion_cruzada.data.MedConsult;
import org.springframework.web.bind.annotation.*;

import com.husj.farmacia.verificacion_cruzada.data.Med;
import com.husj.farmacia.verificacion_cruzada.infraestructure.services.MedsService;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/meds")
@CrossOrigin()
public class MedsController {
    private final MedsService service;
    private final MedDTOsMapper dtOsMapper;

    public MedsController(MedsService service, MedDTOsMapper dtOsMapper) {
        this.service = service;
        this.dtOsMapper = dtOsMapper;
    }

    @GetMapping("")
    public ResponseEntity<List<Med>> listAllMeds(@RequestParam String pattern) {
        List<Med> meds = this.service.listAllMeds(pattern);
        return new ResponseEntity<List<Med>>(meds, HttpStatus.OK);
    }

    @GetMapping("/consult")
    public ResponseEntity<Med> getMeds(
            @RequestParam String medId,
            @RequestParam String codigo,
            @RequestParam String lote) {

        Med meds = this.service.getMedFromDinamica(medId, codigo, lote);
        return new ResponseEntity<>(meds, HttpStatus.OK);
    }

    @PostMapping("/generateCodes")
    public  ResponseEntity<List<String>> generateCodes(@RequestBody List<Med> meds){
        List<String> codes = this.service.generateBarCodes(meds);
        return new ResponseEntity<>(codes, HttpStatus.OK);
    }
}
