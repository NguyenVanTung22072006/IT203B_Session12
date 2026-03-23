package presentation;

import business.DoctorBusiness;

import java.util.Scanner;

public class MainExerciseSumary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Tìm kiếm bác sĩ theo chuyên khoa
//        DoctorBusiness.findDoctorBySpecialty(sc);
//        DoctorBusiness.updatePassword(sc);
        DoctorBusiness.calculatorFeeOfDoctor(sc);

        sc.close();
    }
}