public class q5 {
    public static void main(String[] args) {
        int score=780;
        double income=900000;
        double debtRatio=32;

        String decision;

        if(score<600) {
            decision="Rejected";
        }
        else if(score>=750 && debtRatio<=40) {
            decision="Approved (Prime 9.0%)";
        }
        else if(score>=600 && score<=749 && debtRatio<=35 && income>=400000) {
            decision="Approved (Standard 11.5%)";
        }
        else {
            decision="Manual Review";
        }

        System.out.println("Loan Decision: "+decision);
    }
}
