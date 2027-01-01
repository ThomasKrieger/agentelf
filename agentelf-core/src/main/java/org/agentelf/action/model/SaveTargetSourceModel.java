package org.agentelf.action.model;

import lombok.RequiredArgsConstructor;
import org.agentelf.action.ISaveFile;
import org.agentelf.api.Action;
import org.agentelf.handle.ReferenceTypeHandle;
import org.agentelf.llm.outputformat.OutputFormatJavaClass;
import org.agentelf.target.source.TargetSourceModel;
import org.agentelf.target.source.TargetSourceType;
import org.springframework.stereotype.Component;

import java.nio.file.Path;

import static org.agentelf.action.SaveFile.createTargetFilePath;

@Component
@RequiredArgsConstructor
public class SaveTargetSourceModel {

    private final ISaveFile saveFile;

    @Action(arguments = {"targetSourceModel"})
    public void saveTargetSourceModel(TargetSourceModel targetSourceModel) throws Exception {
        for (ReferenceTypeHandle handle : targetSourceModel.getAllTypeHandles()) {
            TargetSourceType type = targetSourceModel.getType(handle);
            Path targetFile = createTargetFilePath(targetSourceModel.getTarget(), handle.packageName(), handle.name());
            saveFile.saveFile(type.getSourceAsString(),targetFile, new OutputFormatJavaClass());
        }
    }

}
