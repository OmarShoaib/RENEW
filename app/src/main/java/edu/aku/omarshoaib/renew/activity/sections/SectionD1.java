package edu.aku.omarshoaib.renew.activity.sections;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.validatorcrawler.aliazaz.Validator;

import edu.aku.omarshoaib.renew.R;
import edu.aku.omarshoaib.renew.activity.BaseActivity;
import edu.aku.omarshoaib.renew.databinding.ActivitySectionD1Binding;
import edu.aku.omarshoaib.renew.global.AppConstants;
import edu.aku.omarshoaib.renew.model.Form1;

public class SectionD1 extends BaseActivity {

    private final Activity activity = SectionD1.this;
    ActivitySectionD1Binding bi;
    private Form1.SD data;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bi = DataBindingUtil.setContentView(activity, R.layout.activity_section_d1);

        data = Form1.SD.getData();
        if (data == null) {
            data = new Form1.SD();
        }
        bi.setForm(data);
    }

    public void btnContinue(View view) {
        if (!formValidation()) return;
        Form1.SD.saveData(data);
        AppConstants.gotoActivity(activity, SectionE1.class, true);
    }

    public boolean formValidation() {
        return Validator.emptyCheckingContainer(activity, bi.GrpName);
    }
}
