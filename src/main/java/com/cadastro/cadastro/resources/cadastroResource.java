package com.cadastro.cadastro.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframeowrk.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;

import ch.qos.logback.core.model.Model;

import com.cadastro.cadastro.dto.cadastroDTO;

@Controller
public class cadastroResource {
    
    private List<cadastroDTO> cadastros = new ArrayList<>();

    @PostMapping("cadastroPost")
    public String doPost(cadastroDTO, Model model){

        cadastros.add(dto);
        model.addAttribute("cadastros", cadastro)
        return "";
    }    
}
