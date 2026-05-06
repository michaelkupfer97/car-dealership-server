package dealership.net;

import dealership.domain.Car;
import dealership.domain.Customer;
import dealership.domain.Deal;
import dealership.repository.CarRepository;
import dealership.repository.CustomerRepository;
import dealership.repository.DealRepository;
import dealership.service.InventoryService;
import dealership.service.SalesService;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.List;

public class DealershipServer {
    private static final CarRepository carRepository = new CarRepository();
    private static final CustomerRepository customerRepository = new CustomerRepository();
    private static final DealRepository dealRepository = new DealRepository();

    private static final InventoryService inventoryService = new InventoryService(carRepository);

    private static final SalesService salesService = new SalesService(carRepository, customerRepository, dealRepository);


    public static void main(String args[]) throws Exception {
        try (ServerSocket serverSocket = new ServerSocket(5555)){
            System.out.println("Server listening on port 5555...");

            try(Socket socket = serverSocket.accept();
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(),true)){

                System.out.println("Client connected: " + socket.getRemoteSocketAddress());

                String line;
                while ((line = in.readLine()) != null){
                    String response = handle(line);
                    out.println(response);
                }
            }
        }
    }
    private static String handle(String request){
        if(request == null) return "ERROR|EMPTY";
        String [] parts = request.split("\\|");
        String command = parts[0];

        switch(command){
            case "PING":
                return "OK|PONG";

            case "ADD_CAR":
                if(parts.length != 5) return "ERROR|INVALID_ADD_CAR_FORMAT";
                carRepository.add(new Car(parts[1],parts[2],parts[3],Integer.parseInt(parts[4])));
                return "OK";

            case "LIST_CARS":
                List<Car> list = carRepository.findAllCars();
                if(list.isEmpty()) return "OK";

                StringBuilder res = new StringBuilder();
                for (int i = 0; i < list.size(); i++) {
                    Car car = list.get(i);
                    if (i > 0) {
                        res.append(';');
                    }
                    res.append(car.getId()).append(',')
                            .append(car.getManufacturer()).append(',')
                            .append(car.getModel()).append(',')
                            .append(car.getYear()).append(',')
                            .append(car.getStatus());
                }
                return "OK|" + res;

            case "RESERVE":
                if (parts.length != 2) {
                    return "ERROR|INVALID_RESERVE_FORMAT";
                }
                String carId = parts[1].trim();
                try {
                    inventoryService.reserve(carId);
                    return "OK";
                } catch (RuntimeException ex) {
                    return "ERROR|" + ex.getMessage();
                }
            case "ADD_CUSTOMER":
                if (parts.length != 4) return "ERROR|INVALID_ADD_CUSTOMER_FORMAT";
                try {
                    customerRepository.add(new Customer(parts[1], parts[2], parts[3]));
                    return "OK";
                } catch (RuntimeException ex) {
                    return "ERROR|" + ex.getMessage();
                }
            case "SELL":
                if (parts.length != 3) return "ERROR|INVALID_SELL_FORMAT";
                try {
                    Deal deal = salesService.sellToCustomer(parts[1].trim(), parts[2].trim());
                    return "OK|" + deal.getDealId();
                } catch (RuntimeException ex) {
                    return "ERROR|" + ex.getMessage();
                }
            default:
                return "ERROR | UNKNOWN_COMMAND";
        }
    }
}
