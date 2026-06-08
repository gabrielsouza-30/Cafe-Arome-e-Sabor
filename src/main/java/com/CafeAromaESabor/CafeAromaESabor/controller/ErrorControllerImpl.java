package com.CafeAromaESabor.CafeAromaESabor.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class ErrorControllerImpl implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        Integer statusCode = Integer.valueOf(status.toString());

        String errorMessage = "Erro desconhecido";

        if (statusCode == HttpStatus.NOT_FOUND.value()) {
            errorMessage = "Página não encontrada (404)";
        } else if (statusCode == HttpStatus.INTERNAL_SERVER_ERROR.value()) {
            errorMessage = "Erro interno do servidor (500)";
        } else if (statusCode == HttpStatus.BAD_REQUEST.value()) {
            errorMessage = "Requisição inválida (400)";
            errorMessage += " - Verifique se todos os campos do formulário foram preenchidos corretamente";
        } else if (statusCode == HttpStatus.FORBIDDEN.value()) {
            errorMessage = "Acesso proibido (403)";
        }

        model.addAttribute("statusCode", statusCode);
        model.addAttribute("errorMessage", errorMessage);

        return "error";
    }
}

