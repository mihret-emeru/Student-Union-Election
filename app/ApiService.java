public interface ApiService {
    @POST("register/")
    Call<Void> registerUser(@Body User user);

    @POST("login/")
    Call<User> login(@Body LoginRequest request);

    @POST("vote/")
    Call<Void> vote(@Body VoteRequest vote);
}
