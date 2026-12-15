package finalproject;
import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 * Parent class for all SQL service classes
 * @author Alamgir
 */
public abstract class Service {

    protected String command;
    //output stream to send the response to the client
    private ObjectOutputStream output;

    public Service(String command, ObjectOutputStream output)
    {
        this.command = command;
        this.output = output;
    }

    /**
     * abstract method for this abstract class, each child writes its own version of this method
     */
    public abstract void doWork() throws Exception;

    /**
     * Sends one line of text to the client
     * @param message the reply
     */
    protected void reply(String message) throws IOException
    {
        output.writeObject(message);
        output.flush();
    }
}
