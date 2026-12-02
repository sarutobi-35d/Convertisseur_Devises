package com.fadil.currencyconverter.exception;

import com.fadil.currencyconverter.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;

import java.time.LocalDateTime;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(MethodArgumentNotValidException exception, HttpServletRequest request){

        List<String> messages = exception
                .getBindingResult()                                     //RECUP LES RÉSULTATS DE VALIDATION
                .getFieldErrors()                                       // RECUP LES ERREURS ASSOCIÉES AUX CHAMPS DU DTO
                .stream()
                .map(error -> error.getDefaultMessage())      //RECUP LE MESSAGE DÉFINI DANS L'ANNOTATION
                .toList();


        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();

        errorResponseDTO.setTimestamp(LocalDateTime.now());
        errorResponseDTO.setStatus(HttpStatus.BAD_REQUEST.value());
        errorResponseDTO.setError(HttpStatus.BAD_REQUEST.getReasonPhrase());

        if (messages.size() == 1){
            errorResponseDTO.setMessage(messages.get(0));
        } else {
            errorResponseDTO.setMessages(messages);
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDTO);
    }

    @ExceptionHandler(ExchangeRateProviderException.class)
    public ResponseEntity<ErrorResponseDTO> handleProviderException(ExchangeRateProviderException exception){

        boolean providerUnavailable = exception.getCause() instanceof ResourceAccessException;

        HttpStatus httpStatus = providerUnavailable ? HttpStatus.SERVICE_UNAVAILABLE : HttpStatus.BAD_GATEWAY;

        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();

        errorResponseDTO.setTimestamp(LocalDateTime.now());
        errorResponseDTO.setStatus(httpStatus.value());
        errorResponseDTO.setError(httpStatus.getReasonPhrase());
        errorResponseDTO.setMessage(exception.getMessage());

        return ResponseEntity.status(httpStatus).body(errorResponseDTO);
    }

}
