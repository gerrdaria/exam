public class User implements IUser {

    
    private IMediator mediator;

  



    @Override
    public void send(String channel, String message) {
        mediator.sendMessage(channel, message, this);
    }



    @Override
    public void setMediator(IMediator mediator) {
        this.mediator = mediator;
    }
}