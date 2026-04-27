package com.fiabilidev.domain.folders;

import com.fiabilidev.domain.contracts.Contract;
import com.fiabilidev.domain.folders.folderItemTypes.StaticFolderItemTypes;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@DiscriminatorValue(StaticFolderItemTypes.CONTRACT)
@Getter
@Setter
public class ContractFolderItem extends FolderItem {

    @OneToOne
    @JoinColumn(name = "contract_id")
    private Contract contract;

    public ContractFolderItem() {
        super();
        this.setItemType("CONTRACT");
    }
}
