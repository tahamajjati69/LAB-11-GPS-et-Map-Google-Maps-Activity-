package ma.fst.projet.mylocationmap;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import android.location.LocationListener;
import android.location.LocationManager;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private MapView mapView;
    private Marker currentMarker;
    private LocationManager locationManager;

    private static final int REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_main);

        mapView = findViewById(R.id.map);

        mapView.setMultiTouchControls(true);
        mapView.getController().setZoom(15.0);

        locationManager =
                (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        checkPermission();
    }

    /*
     * Vérification permission
     */
    private void checkPermission() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION
                    },
                    REQUEST_CODE);

        } else {

            startLocationUpdates();
        }
    }

    /*
     * Démarrer localisation
     */
    private void startLocationUpdates() {

        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED) {

            locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    2000,
                    5,
                    locationListener
            );
        }
    }

    /*
     * Listener GPS
     */
    private final LocationListener locationListener =
            new LocationListener() {

                @Override
                public void onLocationChanged(Location location) {

                    double latitude = location.getLatitude();
                    double longitude = location.getLongitude();

                    GeoPoint userPosition =
                            new GeoPoint(latitude, longitude);

                    Toast.makeText(
                            MainActivity.this,
                            "Lat : " + latitude + "\nLng : " + longitude,
                            Toast.LENGTH_SHORT).show();

                    if (currentMarker == null) {

                        currentMarker = new Marker(mapView);

                        currentMarker.setTitle("Ma position");

                        currentMarker.setPosition(userPosition);

                        mapView.getOverlays().add(currentMarker);

                    } else {

                        currentMarker.setPosition(userPosition);
                    }

                    mapView.getController().animateTo(userPosition);
                }
            };

    /*
     * Résultat permission
     */
    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults);

        if (requestCode == REQUEST_CODE) {

            if (grantResults.length > 0
                    && grantResults[0]
                    == PackageManager.PERMISSION_GRANTED) {

                startLocationUpdates();

            } else {

                Toast.makeText(
                        this,
                        "Permission refusée",
                        Toast.LENGTH_LONG).show();
            }
        }
    }
}