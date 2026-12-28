package edu.aku.omarshoaib.renew.activity.sections;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import androidx.databinding.DataBindingUtil;

import com.validatorcrawler.aliazaz.Validator;

import edu.aku.omarshoaib.renew.R;
import edu.aku.omarshoaib.renew.activity.BaseActivity;
import edu.aku.omarshoaib.renew.activity.EndingAC;
import edu.aku.omarshoaib.renew.databinding.ActivitySectionA1Binding;
import edu.aku.omarshoaib.renew.global.AppConstants;
import edu.aku.omarshoaib.renew.model.Form1;

public class SectionA1 extends BaseActivity {

    private final Activity activity = SectionA1.this;
    ActivitySectionA1Binding bi;
    private Form1.SA sA;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bi = DataBindingUtil.setContentView(activity, R.layout.activity_section_a1);

        sA = Form1.SA.getData();
        if (sA == null) {
            sA = new Form1.SA();
        }
        bi.setForm(sA);
    }

    public void btnContinue(View view) {
        if (!formValidation()) return;
        Form1.SA.saveData(sA);
        if (sA.getA104().equals("2") || sA.getA105().equals("2") || sA.getA106().equals("2")) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("complete", false);
            AppConstants.gotoActivity(activity, EndingAC.class, true, bundle);
        } else {
            AppConstants.gotoActivity(activity, SectionA2.class, true);
        }
    }

    public boolean formValidation() {
        return Validator.emptyCheckingContainer(activity, bi.GrpName);
    }
}
