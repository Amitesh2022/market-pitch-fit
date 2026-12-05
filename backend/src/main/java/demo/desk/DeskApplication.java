package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Canal bakery frontage","East market coordinator","Food market","Proposed","PITCH-17",LocalDate.now().plusDays(2),"Confirm the first reading and keep notes for the next check.",240,180));
  repo.insert("2",new DeskRecord.Input("Linden ceramics table","Operations desk","Craft market","Measuring","PITCH-18",LocalDate.now().plusDays(6),"Compare the sample record with the latest plan.",220,200));
  repo.insert("3",new DeskRecord.Input("Reuse books stand","West review team","Reuse market","Fits","PITCH-19",LocalDate.now().plusDays(10),"The assigned reviewer confirmed the sample result and recorded the evidence.",180,200));
  repo.insert("4",new DeskRecord.Input("West produce trolley","East market coordinator","Food market","Proposed","PITCH-21",LocalDate.now().plusDays(14),"Follow up with the owner before the next review.",210,180));
  repo.insert("5",new DeskRecord.Input("Gallery print display","Operations desk","Craft market","Measuring","PITCH-22",LocalDate.now().plusDays(18),"Check the remaining gap against the agreed scope.",190,170));
  repo.insert("6",new DeskRecord.Input("Saturday repair stall","West review team","Reuse market","Fits","PITCH-23",LocalDate.now().plusDays(22),"The reviewer confirmed the recorded values and closed the sample.",170,190));
  }};
 }
}
