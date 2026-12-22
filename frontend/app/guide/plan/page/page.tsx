import Title from "@/shared/components/Title/Title"
import PlanList from "../PlanList"
import { pageList } from "../planData"

const page = () => {
  return (
    <div className="content">
      <Title title="Pages" desc="만들어야 하는 페이지입니다." />
      <PlanList datas={pageList} />
    </div>
  )
}
export default page
