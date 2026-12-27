package hardware.service.booking.servicelayer;
import hardware.service.booking.DTO.UserEmailDto;
/** Outbound mail is disabled: this public demo never contacts real recipients. */
public class SendMessage {
    public void send(UserEmailDto user){throw new UnsupportedOperationException("Email is disabled in the demo");}
}
