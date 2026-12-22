import Link from "next/link";
import cn from "@/shared/utils/cn";
import { PlanItem } from "./planData";
import "./plan.css"

type PlanListProps = {
  datas: PlanItem[];
}

const PlanList = ({ datas }: PlanListProps) => {
  const doneCount = datas.filter((data) => data.status === "완료").length;
  const fixCount = datas.filter((data) => data.status === "수정 필요").length;
  const planCount = datas.filter((data) => data.status === "예정").length;
  const undecidedCount = datas.filter((data) => data.status === "미정").length;

  return (
    <div className="planList">
      <p className="planCount">
        완료 {doneCount}
        {fixCount > 0 && ` · 수정 필요 ${fixCount}`} · 예정 {planCount}
        {undecidedCount > 0 && ` · 미정 ${undecidedCount}`} / 전체 {datas.length}
      </p>

      <table>
        <thead>
          <tr>
            <th>상태</th>
            <th>이름</th>
            <th>파일 경로</th>
            <th>쓰는 곳</th>
            <th>설명</th>
          </tr>
        </thead>
        <tbody>
          {datas.map((data) => (
            <tr key={data.name}>
              <td className={cn(data.status === "완료" && "planDone", data.status === "수정 필요" && "planFix", data.status === "미정" && "planUndecided")}>{data.status}</td>
              <th>{data.name}</th>
              <td>{data.href ? <Link href={data.href}>{data.file}</Link> : data.file}</td>
              <td>{data.where}</td>
              <td>{data.desc}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  )
}
export default PlanList
