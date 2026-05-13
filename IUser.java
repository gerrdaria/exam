public interface IUser {

    

    void setMediator(IMediator mediator);

    void send(String channel, String message);
}