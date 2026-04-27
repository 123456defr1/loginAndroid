package itca.sv.edu.fapbloginusuarios;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText usuario,password;
    private String resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
         usuario= findViewById(R.id.eTUser);
        password=findViewById(R.id.eTPassw);
    }

    public void VerificarDatos(View view) {
        String url="http://192.168.138.61/appi/validacion.php";
        AsyncHttpClient cliente = new AsyncHttpClient();
        RequestParams parametros= new RequestParams();
        parametros.put("usu",usuario.getText().toString());
        parametros.put("pas",password.getText().toString());
        cliente.post(url, parametros, new AsyncHttpResponseHandler() {
            @Override
            public void onSuccess(int responseCode, Header[] responseheaders, byte[] responseBody) {
                if (responseCode==200){

                    try {
                        String respuesta= new String(responseBody);
                        JSONObject MiJson= new JSONObject(respuesta);
                        if (MiJson.names().get(0).equals("exito")){
                            resultado= MiJson.getString("usuario");
                            if (MiJson.getString("tipo").equals(1)){
                                Intent venatana = new Intent(MainActivity.this, adminActivity.class);
                                startActivity(venatana);

                            }else {
                                Intent venatana = new Intent(MainActivity.this, UserActivity.class);
                                startActivity(venatana);


                            }
                        }else {
                            resultado=MiJson.getString("error");
                        }

                        Toast.makeText(MainActivity.this, resultado, Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        Toast.makeText(MainActivity.this, "Error de Json", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(int ErrorCode, Header[] headers, byte[] bytes, Throwable throwable) {
                Toast.makeText(MainActivity.this, "Error en la conexion", Toast.LENGTH_SHORT).show();
            }
        });
    }
}