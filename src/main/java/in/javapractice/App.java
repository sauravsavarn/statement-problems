package in.javapractice;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        List<Payment> expectedPayments = List.of(
                new Payment("p1","a1","m1",100.00,"INR","PENDING"),
                new Payment("p2","a2","m2",50.00,"INR","PENDING"),
                new Payment("p3","a1","m3",25.00,"INR","PENDING")
        );

        List<Payment> processedPayments = List.of(
                new Payment("p1","a1","m1",100.00,"INR","COMPLETED"),
                new Payment("p2","a2","m2",55.00,"INR","COMPLETED"),
                new Payment("p4","a3","m2",10.00,"INR","FAILED")
        );


        /// problem 3
        //Return a Map<String, List<String>> of accountId -> list of failed paymentIds from processedPayments where status == "FAILED".
        List<Payment> failedPaymentsList = processedPayments.stream().filter(pay -> pay.status.equalsIgnoreCase("FAILED")).collect(Collectors.toList());
        Map<String, List<Payment>> mapFailedPay = Map.of("FAILED_PAY", failedPaymentsList);
        System.out.println("mapFailedPay => " + mapFailedPay);

        /// problem 2
        //Find paymentIds that are present in both but the amount differs (tolerance 0.01).
        Stream<Payment> stream2 = expectedPayments.stream();
        stream2.forEach(payment -> {
            AtomicBoolean isPresent = new AtomicBoolean(false);
            Stream<Payment> stream1 = processedPayments.stream();
            stream1.forEach(payment1 -> {
                if(payment.paymentId==payment1.paymentId &&  (payment.amount-payment1.amount) <= 0.01 ) isPresent.set(true);
            });
            if(isPresent.get()==true) System.out.println("Pay That Differs :: " + payment.paymentId);
        });


        //problem 1
        //Find paymentIds present in expectedPayments but missing in processedPayments.
        Stream<Payment> stream22 = expectedPayments.stream();
        stream22.forEach(payment -> {
            AtomicBoolean isPresent = new AtomicBoolean(false);
            Stream<Payment> stream11 = processedPayments.stream();
            stream11.forEach(payment1 -> {
                if(payment.paymentId==payment1.paymentId) isPresent.set(true);
            });
            if(isPresent.get()==false) System.out.println("Pay That Is Missing :: " + payment.paymentId);
        });
    }
}
