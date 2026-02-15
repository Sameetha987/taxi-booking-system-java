import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private List<Taxi> taxis;
    private int bookingId;

    BookingSystem(int taxiCount){
        taxis = new ArrayList<>();
        for(int i = 1; i <= taxiCount; i++){
            taxis.add(new Taxi(i));
        }
    }

    private int calculateCharges(char pickup, char drop){
        int charges = 100;
        int distance = Math.abs(pickup - drop) * 15;
        charges += (distance - 5) * 10;
        return charges;
    }

    Taxi findTaxi(char pickup, int pickupTime){
          List<Taxi> freeTaxis = new ArrayList<>();
          for(Taxi t : taxis){ //iterate all available taxis
              if(t.isFree(pickup,pickupTime))
                  freeTaxis.add(t);//add all available taxis with free time.
          }
          //in this list of free taxis we need to find close distance taxi

          if(freeTaxis.isEmpty())
              return null;//if no free taxi available don't do further process

          int minDistance = Integer.MAX_VALUE;
          for(Taxi t : freeTaxis){
              int distance = Math.abs(pickup - t.getCurrentSpot());
              minDistance = Math.min(minDistance,distance);
          }

          List<Taxi> closestTaxis = new ArrayList<>();
          for(Taxi t : freeTaxis){
              int distance = Math.abs(pickup - t.getCurrentSpot());
              if(distance == minDistance)
                  closestTaxis.add(t);
          }

          Taxi selected = closestTaxis.get(0);
          for(Taxi t : closestTaxis){
              if(t.getEarnings() < selected.getEarnings())
                  selected = t;
          }

          return selected;
    }

    void bookTaxi(Customer c){
        Taxi selected = findTaxi(c.getPickup(), c.getPickupTime());

        if(selected == null){
            System.out.println("No Taxi is Available");
            return;
        }

        int travelTime = Math.abs(c.getPickup() - c.getDrop());
        int dropTime = c.getPickupTime() + travelTime;
        int charges = calculateCharges(c.getPickup(),c.getDrop());
        Booking booking = new Booking(bookingId, dropTime, charges, c);
        bookingId++;

        selected.assignBookings(booking);
        selected.setFreeTime(dropTime);
        selected.setEarnings(selected.getEarnings() + charges);
        selected.setCurrentSpot(c.getDrop());

        System.out.println("Taxi - "+selected.getTaxiId()+" is allocated.");
    }

    void displayTaxi(){
        System.out.println();
        System.out.println();
        for(Taxi t : taxis){
            System.out.println("Taxi-"+t.getTaxiId()+ " Earnings: "+t.getEarnings());
            System.out.println();
            System.out.println("Booking Id\tCustomer Id\tFrom\tTo\tPickup time\tDrop Time\tAmount");
            for(Booking b : t.getBookings()){
                System.out.println("\t"+b.getBookingId()+"\t\t\t"+b.getCustomerId()
                        +"\t\t"+b.getPickUpPoint()+"\t\t"+b.getDropPoint()
                        +"\t\t"+b.getPickUpTime()+"\t\t\t"+b.getDropTime()+"\t\t"
                        +b.getAmount());
            }
            System.out.println();
        }
    }

}
