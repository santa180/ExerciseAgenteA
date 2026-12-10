/////*
//// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
//// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
//// */
////package co.edu.sena.exerciseagentea.utils;
////
////import java.time.LocalDate;
////import java.time.ZoneId;
////import java.util.Date;
/////**
//// *
//// * @author juangil
//// * fecha 10/12/26
//// */
////public class ConvertUtils {
////    private static ConvertUtils instance = null;
////        public ConvertUtils(){
////        }
////        public static ConvertUtils getInstance(){
////            if (instance == null){
////                instance = new ConvertUtils();
////            }
////            return instance;
////        }
////        /**
////         * convierte un dato de localdate a utils
////         * @param localDate
////         * @return 
////         */
////public Date localDateToDate(LocalDate localDate){
////    return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
////}
////public LocalDate dateToLocalDate(Date date){
////    return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
////    
////}
////    
////}
