package com.company.sgtcbceao.view.saisietaux;

import com.company.sgtcbceao.entity.SaisieTaux;

import com.company.sgtcbceao.view.main.MainView;

import com.vaadin.flow.router.Route;
import io.jmix.flowui.view.*;


@Route(value = "saisie-taux", layout = MainView.class)
@ViewController(id = "tauxchange_SaisieTaux.list")
@ViewDescriptor(path = "saisie-taux-list-view.xml")
@LookupComponent("saisieTauxesDataGrid")
@DialogMode(width = "64em")
public class SaisieTauxListView extends StandardListView<SaisieTaux> {
}