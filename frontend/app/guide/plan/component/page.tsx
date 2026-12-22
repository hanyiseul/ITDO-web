import Title from "@/shared/components/Title/Title"
import PlanList from "../PlanList"
import { componentList } from "../planData"

const page = () => {
  return (
    <div className="content">
      <Title title="Components" desc="시안에 필요한 컴포넌트입니다." />
      <PlanList datas={componentList} />
    </div>
  )
}
export default page
