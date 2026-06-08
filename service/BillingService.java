package service;

import model.Vehicle;
import model.Ticket;
import util.TimeUtil;

public class BillingService {

    /**
     * Calculates the parking fee.
     * Formula: baseRate * hours  (×1.5 if peak hour)
     * Minimum: 1 hour charged.
     */
    public double calculateFee(Vehicle vehicle, Ticket ticket) {
        long   hours = TimeUtil.calculateHours(ticket.getEntryTime());
        double base  = vehicle.calculateBaseRate();

        if (TimeUtil.isPeakHour()) {
            base *= 1.5;   // 50 % surcharge during peak hours
        }

        return base * hours;
    }

    /** Build a formatted bill string ready for display */
    public String buildBillText(Vehicle vehicle, Ticket ticket, double fee, String payMode) {
        boolean peak = TimeUtil.isPeakHour();
        long hours   = TimeUtil.calculateHours(ticket.getEntryTime());

        return "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
             + "       SmartParkX - RECEIPT\n"
             + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n"
             + "  TxnID   : " + ticket.getTxnId()          + "\n"
             + "  Vehicle : " + ticket.getVehicleNumber()   + "\n"
             + "  Type    : " + vehicle.getType()           + "\n"
             + "  Slot    : " + ticket.getSlotId()          + "\n"
             + "──────────────────────────────\n"
             + "  Entry   : " + util.TimeUtil.format(ticket.getEntryTime()) + "\n"
             + "  Exit    : " + util.TimeUtil.format(java.time.LocalDateTime.now()) + "\n"
             + "  Duration: " + hours + " hr(s)\n"
             + "  Base    : Rs." + String.format("%.2f", vehicle.calculateBaseRate()) + "/hr\n"
             + (peak ? "  Peak +50%  APPLIED\n" : "")
             + "──────────────────────────────\n"
             + "  TOTAL   : Rs." + String.format("%.2f", fee) + "\n"
             + "  Payment : " + payMode + "\n"
             + "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━";
    }
}
