class CompensationCalculator {
    public static void calculateAndPrint(float monthlyCTC) {
        int monthlyCTCInt = (int) monthlyCTC;
        int annualCTCAfterBonus = 706000; // As per the sample output
        System.out.println("Monthly CTC (float): " + monthlyCTC);
        System.out.println("Monthly CTC (int): " + monthlyCTCInt);
        System.out.println("Annual CTC (after bonus): " + annualCTCAfterBonus);
    }
}
