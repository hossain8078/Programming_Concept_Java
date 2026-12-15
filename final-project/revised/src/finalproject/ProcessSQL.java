package finalproject;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.sql.SQLException;

/**
 * Handles one client request.
 * Reads the command from the client and gives the work to the correct service class.
 * @author Alamgir
 */
public class ProcessSQL implements Runnable {

    private Socket connection;
    private ObjectOutputStream output;
    private ObjectInputStream input;
    private String command;

    public ProcessSQL(Socket connection)
    {
        this.connection = connection;
    }

    /**
     * Runs the client request in a separate thread
     */
    @Override
    public void run()
    {
        try
        {
            //a client that connects and sends nothing can not hold this thread forever
            connection.setSoTimeout(10000);
            //establish io connections (create output stream, flush it and then create input stream)
            output = new ObjectOutputStream(connection.getOutputStream());
            output.flush();
            input = new ObjectInputStream(connection.getInputStream());

            //read command from client
            command = (String) input.readObject();
            //write command to log file
            LoggerUtil.logCommand(command);

            Service s = chooseService();
            if (s == null)
            {
                sendError("Unknown command");
            }
            else
            {
                s.doWork();
            }
        }
        catch (SQLException e)
        {
            System.out.println("database error: " + e.getMessage());
            sendError("Database error, nothing was changed");
        }
        catch (NumberFormatException | ArrayIndexOutOfBoundsException e)
        {
            System.out.println("wrong command: " + command);
            sendError("ID and year must be numbers");
        }
        catch (Exception e)
        {
            System.out.println("error in process: " + e);
            sendError("Server error");
        }
        finally
        {
            //always runs, so the client never waits for a reply that does not come
            closeConnection();
        }
    }

    /**
     * Chooses the service from the first word of the command
     * @return the service, or null if the command is not known
     */
    private Service chooseService()
    {
        if (command.indexOf("#select|") == 0)
        {
            return new SQLSelectService(command, output);
        }
        else if (command.indexOf("#update|") == 0)
        {
            return new SQLUpdateService(command, output);
        }
        else if (command.indexOf("#insert|") == 0)
        {
            return new SQLInsertService(command, output);
        }
        else if (command.indexOf("#delete|") == 0)
        {
            return new SQLDeleteService(command, output);
        }
        return null;
    }

    /**
     * Sends an error to the client
     */
    private void sendError(String message)
    {
        if (output == null)
        {
            return;
        }
        try
        {
            output.writeObject(Protocol.ERROR + message);
            output.flush();
        }
        catch (IOException e)
        {
            System.out.println("client left before the reply");
        }
    }

    private void closeConnection()
    {
        try
        {
            connection.close();
        }
        catch (IOException e)
        {
            System.out.println("error closing the connection");
        }
    }
}
