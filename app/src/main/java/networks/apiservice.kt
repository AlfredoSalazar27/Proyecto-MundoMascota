package networks


import models.ApiResponse
import models.CompraRequest
import models.LoginRequest
import models.UsuarioRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("usuarios")
    suspend fun registrarUsuario(@Body usuario: UsuarioRequest): Response<ApiResponse>

    @POST("compras")
    suspend fun guardarCompra(@Body compra: CompraRequest): Response<ApiResponse>

    @GET("compras")
    suspend fun obtenerHistorial(): Response<List<CompraRequest>>

    @POST("login")
    suspend fun login(@Body body: LoginRequest): Response<ApiResponse>

}