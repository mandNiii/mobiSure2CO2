package com.fiabilidev.domain.folders;

import com.fiabilidev.domain.contracts.Assistance;
import com.fiabilidev.domain.folders.folderItemTypes.StaticFolderItemTypes;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue(StaticFolderItemTypes.ASSISTANCE)
@Getter
@Setter
public class AssistanceFolderItem extends FolderItem {

    @OneToOne
    @JoinColumn(name = "assistance_id")
    private Assistance assistance;

    public AssistanceFolderItem() {
        super();
        this.setItemType("ASSISTANCE");
    }
}
