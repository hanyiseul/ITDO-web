import GuideBox from "@/shared/components/guideBox/GuideBox"
import Logo from "@/shared/components/Logo/Logo"
import Title from "@/shared/components/Title/Title"

const basicCode = `<Logo />`

const page = () => {
  return (
    <div className="content">
      <Title
        title="Logo"
        desc="Header와 Footer에서 사용합니다. 누르면 첫 화면으로 이동합니다."
      />

      <GuideBox
        title="기본"
        code={basicCode}
        collapsible
      >
        <Logo />
      </GuideBox>
    </div>
  )
}
export default page
