package vn.iostar.Model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryModel {

    private Long categoryId;

    @NotBlank(message = "Name is required")
    private String name;

    private String description;

    // để phân biệt add mới hay update
    private Boolean IsEdit = false;

	public void setIsEdit(boolean b) {
		// TODO Auto-generated method stub
		this.IsEdit = b;
		
	}

	public boolean getIsEdit() {
		// TODO Auto-generated method stub
		return this.IsEdit;
	}
}