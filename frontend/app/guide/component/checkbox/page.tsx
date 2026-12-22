import { Checkbox } from "@/shared/components/Checkbox/Checkbox"
import GuideBox from "@/shared/components/guideBox/GuideBox"
import Title from "@/shared/components/Title/Title"

const basicCode = `<Checkbox text="개인정보 수집·이용에 동의합니다." />
<Checkbox text="선택된 상태" defaultChecked />`

const disabledCode = `<Checkbox text="선택할 수 없음" disabled />
<Checkbox text="선택된 채로 고정" defaultChecked disabled />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="Checkbox"
        desc="동의 여부나 여러 항목을 고를 때 씁니다. 문의 페이지의 개인정보 동의에 들어갑니다."
      />

      <GuideBox
        title="기본"
        code={basicCode}
        collapsible
      >
        <Checkbox text="개인정보 수집·이용에 동의합니다." />
        <Checkbox text="선택된 상태" defaultChecked />
      </GuideBox>

      <GuideBox
        title="Disabled"
        code={disabledCode}
        collapsible
      >
        <Checkbox text="선택할 수 없음" disabled />
        <Checkbox text="선택된 채로 고정" defaultChecked disabled />
      </GuideBox>
    </div>
  )
}
export default page
