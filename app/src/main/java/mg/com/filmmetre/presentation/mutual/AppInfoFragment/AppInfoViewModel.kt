package mg.com.filmmetre.presentation.mutual.AppInfoFragment

import androidx.lifecycle.ViewModel

class AppInfoViewModel : ViewModel() {

    fun getEditionAndDeveveloperInfo() : String
    {
        val bilgi = "<html><head></head><body>" +
                "<font face='verdana' size='3'><b>Film Metre v1.0.3</b></font><br/><br/>" +
                "<font face='verdana' size='2'>Developer Muzaffer GÖK (2015 - 2021)</font><br/><br/>" +
                "<font face='verdana' size='1'>muzaffergok064@yahoo.com</font>" +
                "</body></html>"

        return bilgi
    }
}