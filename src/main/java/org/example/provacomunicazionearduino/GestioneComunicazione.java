import com.fazecast.jSerialComm.SerialPort;

public class GestioneComunicazione {

    GestioneComunicazione object;
    SerialPort sp;

    private GestioneComunicazione(){
        sp = SerialPort.getCommPort("COM4");
        sp.setComPortParameters(9600, 8, 1, 0);
        sp.setComPortTimeouts(SerialPort.TIMEOUT_WRITE_BLOCKING, 0, 0);

    }

    public GestioneComunicazione getObject() {
        if(object == null){
            object = new GestioneComunicazione();
        }
        return object;
    }
}
