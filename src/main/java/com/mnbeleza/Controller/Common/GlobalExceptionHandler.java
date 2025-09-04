package com.mnbeleza.Controller.Common;

import com.mnbeleza.Controller.Dto.CampodeErros;
import com.mnbeleza.Controller.Dto.RespostaErro;
import com.mnbeleza.Controller.Exceptions.OperacaoNaoPermitidaException;
import com.mnbeleza.Controller.Exceptions.RegistroDuplicadoException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public RespostaErro handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        List<FieldError> fieldErrors = e.getFieldErrors();

        List<CampodeErros> listaDeErros = fieldErrors.stream()
                .map(fe -> new CampodeErros(fe.getField(), fe.getDefaultMessage()))
                .collect(Collectors.toList());

        return new RespostaErro(
                HttpStatus.UNPROCESSABLE_ENTITY.value(),
                "Erro de Validação",
                listaDeErros
        );
    }
    @ExceptionHandler(RegistroDuplicadoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public RespostaErro handleRegistroDuplicadoException(RegistroDuplicadoException e){
        return RespostaErro.conflito(e.getMessage());
    }

    @ExceptionHandler(OperacaoNaoPermitidaException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public RespostaErro handleOperacaoNaoPermitidaException(OperacaoNaoPermitidaException e) {
        return RespostaErro.respostaPadrao(e.getMessage());
    }
}